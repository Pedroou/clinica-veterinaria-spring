package br.edu.ifrs.osorio.tads.clinicaveterinaria.service;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Animal;
import br.edu.ifrs.osorio.tads.clinicaveterinaria.model.Consulta;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class RelatorioService {

    public byte[] gerarRelatorioAnimais(List<Animal> dados) {
        JasperPrint jasperPrint = null;
        byte[] pdf = null;

        try {
            InputStream relatorioStream = new ClassPathResource("relatorios/lista_animais.jasper").getInputStream();

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dados);

            jasperPrint = JasperFillManager.fillReport(relatorioStream, null, dataSource);
            pdf = JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (JRException e) {
            System.out.println("Erro relatório: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("Erro arquivo: " + e.getMessage());

        }
        return pdf;

    }

    public byte[] gerarRelatorioPDFConsultasPorPeriodo(List<Consulta> dados, LocalDate data_inicial, LocalDate data_final, String situacao) {
        JasperPrint jasperPrint = null;
        byte[] pdf = null;

        try {
            InputStream relatorioStream = new ClassPathResource("relatorios/lista_consultas_param.jasper").getInputStream();

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dados);

            Map<String,Object> parametros = new HashMap<>();
            parametros.put("data_inicial", data_inicial);
            parametros.put("data_final", data_final);
            parametros.put("situacao", situacao);
            parametros.put(JRParameter.REPORT_LOCALE, new Locale("pt", "BR"));

            jasperPrint = JasperFillManager.fillReport(relatorioStream, parametros, dataSource);
            pdf = JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (JRException e) {
            System.out.println("Erro relatório: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("Erro arquivo: " + e.getMessage());

        }
        return pdf;

    }

}
