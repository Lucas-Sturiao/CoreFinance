package com.financeapi.repository;

import com.financeapi.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    // Todas as transações do usuário
    List<Transacao> findByUserId(String userId);

    // Buscar por ID garantindo que pertence ao usuário
    Optional<Transacao> findByIdAndUserId(Long id, String userId);

    // Por tipo filtrado pelo usuário
    List<Transacao> findByUserIdAndTipo(String userId, Transacao.Tipo tipo);

    // Por categoria filtrado pelo usuário
    List<Transacao> findByUserIdAndCategoria(String userId, Transacao.Categoria categoria);

    // Por mês/ano filtrado pelo usuário
    @Query("SELECT t FROM Transacao t WHERE t.userId = :userId AND MONTH(t.data) = :mes AND YEAR(t.data) = :ano")
    List<Transacao> findByUserIdAndMesAndAno(@Param("userId") String userId,
                                             @Param("mes") int mes,
                                             @Param("ano") int ano);
}