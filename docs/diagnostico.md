# Diagnóstico

A versão recebida publicava a porta 8080, exigia configuração manual, usava rotas sem v1 e produzia ApiError. A revisão introduziu a porta 8090, GET /api/v1/info, rotas versionadas, ProblemDetail e geração local de chave. A integração passou de H2 com criação automática para PostgreSQL com Flyway. O workflow verifica testes e inicialização da pilha. A execução do workflow, o resultado oficial dos quinze passos e a URL de implantação dependem do ambiente publicado.
