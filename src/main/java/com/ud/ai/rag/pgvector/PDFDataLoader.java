package com.ud.ai.rag.pgvector;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;


@Component
public class PDFDataLoader {

    Logger log = LoggerFactory.getLogger(PDFDataLoader.class);

    private final VectorStore vectorStore;

    private final JdbcClient jdbcClient;

    @Value("classpath:/docs/Credit Guide and Privacy Statement - Home Loans - October 2025.pdf")
    private Resource pdfResource;

    public PDFDataLoader(VectorStore vectorStore, JdbcClient jdbcClient) {
        this.vectorStore = vectorStore;
        this.jdbcClient = jdbcClient;
    }

    @PostConstruct
    public void load() {

        long count = jdbcClient.sql("select * from vector_store")
                .query(Integer.class)
                .stream().count();

        log.info("Loaded {} records from vector store", count);

        if (count == 0L) {
            log.info("Loading data from PDF to vector store");

            PagePdfDocumentReader reader = new PagePdfDocumentReader(pdfResource);

            var textSplitter = TokenTextSplitter.builder()
                    //.withChunkSize(100)
                    .build();
            vectorStore.accept(textSplitter.apply(reader.get()));

            log.info("Application is ready to serve from Vector Store");
        }
    }
}
