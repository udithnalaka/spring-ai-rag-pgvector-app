# Spring AI - RAG with PgVector

A simple RAG (Retrieval Augmented Generation) application using Spring AI to read a PDF document and stuff the user prompt, 
so the LLM is passed the relevant information from the embeddings in the PgVector store to get an accurate answer from the OpenAI LLM.

### Tools & Frameworks

* Java 21
* SpringBoot 4.0.5
* Spring AI
* OpenAI (chat model: gpt-4.1-mini)
* Postgres - PgVector store
* Docker Desktop

### Implementation tasks

1. Have an AI model API key to connect to the LLM (OpenAI used here)
2. application.yaml - configure with the postgres database and AI related configs (chat model & pgvector)
3. compose.yaml - configure to run postgres database as a docker container.
4. PDFDataLoader.java - Once Spring context is initialized, the load() method runs to read the PDF file and load to the pgvector store.
    ![img_7.png](img_7.png)

    ![img_4.png](img_4.png)


5. RagChatController.java - use the Spring AI's ChatClient to use the QuestionAnswerAdvisor to pull the relevant embeddings
from the vector store for the user prompt which in this case is "Who are the loan providers in 2025 for home loans?"

    ![img_5.png](img_5.png)


6. Run the application and navigate to the endpoint from browser( or postman, curl in terminal)
       
       mvn spring-boot:run

       http://localhost:8080/api/v1/rag/
    ![img_3.png](img_3.png)


7. Docker Desktop should be running and when the application starts the `compose.yaml` file should run the pgvector as a docker container.

    ![img_6.png](img_6.png)


8. Make sure to create the table (vector_store) once the postgres container is up and running. Required SQL statements are in `schema.sql` file.

    connect to the postgres container to run the sql commands.
           
       psql -U postgres -h localhost -p 5432

