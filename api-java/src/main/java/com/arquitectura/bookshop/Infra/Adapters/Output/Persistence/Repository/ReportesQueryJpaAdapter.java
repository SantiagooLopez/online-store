package com.arquitectura.bookshop.Infra.Adapters.Output.Persistence.Repository;

import com.arquitectura.bookshop.Application.Ports.Output.ReportesQueryPort;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.query.NativeQuery;
import org.hibernate.transform.AliasToEntityMapResultTransformer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Component
public class ReportesQueryJpaAdapter implements ReportesQueryPort {

    @PersistenceContext
    private EntityManager em;

    // ------------------ Núcleo (con rango) ------------------

    @Override
    public List<Map<String, Object>> ventasPorDia(Instant from, Instant to) {
        String sql = """
            SELECT CONVERT(date, o.created_at) AS dia,
                   SUM(o.total)                AS totalDia,
                   COUNT(*)                    AS ordenes
            FROM ORDERS o
            WHERE o.created_at BETWEEN :from AND :to
            GROUP BY CONVERT(date, o.created_at)
            ORDER BY dia
        """;
        return em.createNativeQuery(sql)
                .setParameter("from", from)
                .setParameter("to", to)
                .unwrap(NativeQuery.class)
                .setTupleTransformer(AliasToEntityMapResultTransformer.INSTANCE)
                .getResultList();
    }

    @Override
    public List<Map<String, Object>> topLibrosVendidos(Instant from, Instant to, int limit) {
        String sql = """
            SELECT oi.book_id       AS bookId,
                   SUM(oi.quantity) AS qty
            FROM ORDER_ITEMS oi
            JOIN ORDERS o ON o.order_id = oi.order_id
            WHERE o.created_at BETWEEN :from AND :to
            GROUP BY oi.book_id
            ORDER BY qty DESC
        """;
        return em.createNativeQuery(sql)
                .setParameter("from", from)
                .setParameter("to", to)
                .setMaxResults(limit)
                .unwrap(NativeQuery.class)
                .setTupleTransformer(AliasToEntityMapResultTransformer.INSTANCE)
                .getResultList();
    }

    @Override
    public BigDecimal totalVendido(Instant from, Instant to) {
        String sql = """
            SELECT COALESCE(SUM(o.total), 0)
            FROM ORDERS o
            WHERE o.created_at BETWEEN :from AND :to
        """;
        Object r = em.createNativeQuery(sql)
                .setParameter("from", from)
                .setParameter("to", to)
                .getSingleResult();
        return (r == null) ? BigDecimal.ZERO : new BigDecimal(r.toString());
    }

    // ------------------ Inventario ------------------

    @Override
    public List<Map<String, Object>> stockBajo(int umbral) {
        String sql = """
            SELECT i.book_id AS bookId,
                   i.stock   AS stock
            FROM INVENTORY i
            WHERE i.stock < :umbral
            ORDER BY i.stock ASC
        """;
        return em.createNativeQuery(sql)
                .setParameter("umbral", umbral)
                .unwrap(NativeQuery.class)
                .setTupleTransformer(AliasToEntityMapResultTransformer.INSTANCE)
                .getResultList();
    }

    // ------------------ Compatibilidad ------------------

    @Override
    public List<Map<String, Object>> ventasPorPeriodo(Instant from, Instant to) {
        return ventasPorDia(from, to);
    }

    @Override
    public List<Map<String, Object>> topLibros(int limit) {
        String sql = """
            SELECT oi.book_id       AS bookId,
                   SUM(oi.quantity) AS qty
            FROM ORDER_ITEMS oi
            JOIN ORDERS o ON o.order_id = oi.order_id
            GROUP BY oi.book_id
            ORDER BY qty DESC
        """;
        return em.createNativeQuery(sql)
                .setMaxResults(limit)
                .unwrap(NativeQuery.class)
                .setTupleTransformer(AliasToEntityMapResultTransformer.INSTANCE)
                .getResultList();
    }

    @Override
    public List<Map<String, Object>> inventarioBajo(int threshold) {
        return stockBajo(threshold);
    }
}
