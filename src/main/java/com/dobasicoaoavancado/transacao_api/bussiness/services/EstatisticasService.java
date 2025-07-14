package com.dobasicoaoavancado.transacao_api.bussiness.services;

import com.dobasicoaoavancado.transacao_api.dtos.EstatisticasResponseDTO;
import com.dobasicoaoavancado.transacao_api.dtos.TransacaoRequestDTO;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
@Slf4j
public class EstatisticasService {

    private final TransacaoService transacaoService;


    public EstatisticasResponseDTO calcularEstatisticasTransacoes(Integer intervaloBusca) {

        log.info("Iniciada busca de estatisticas de transações pelo periodo de tempo" + intervaloBusca);

        long start = System.currentTimeMillis();

        List<TransacaoRequestDTO> transacoes = transacaoService.buscarTransacoes(intervaloBusca);

        if(transacoes.isEmpty()){
            return new EstatisticasResponseDTO(0l,0.0,0.0,0.0,0.0);
        }

        DoubleSummaryStatistics estatisticasTransacoes = transacoes.stream().mapToDouble(TransacaoRequestDTO::valor)
                .summaryStatistics();

        long finish = System.currentTimeMillis();
        long tempoRequisicao = finish - start;
        System.out.println("Tempo de requisição: " + tempoRequisicao + "milissegundos");

        log.info("Estatisticas retornadas com sucesso");

        return new EstatisticasResponseDTO
                (estatisticasTransacoes.getCount(),
                estatisticasTransacoes.getSum(), estatisticasTransacoes.getAverage(),
                estatisticasTransacoes.getMin(), estatisticasTransacoes.getMax());
    }


}

