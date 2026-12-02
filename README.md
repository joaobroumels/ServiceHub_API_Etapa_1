# ServiceHub

Com Docker aberto, execute `docker compose up -d --build` na raiz. Confira `docker compose ps`, abra http://localhost:8090/api/v1/info e a documentação em http://localhost:8090/docs. A saúde está em /actuator/health. O PostgreSQL mantém os dados em um volume.

Com Java 21 e Docker, execute `./mvnw verify` (no PowerShell, `.\mvnw.cmd verify`). A primeira execução baixa o Maven. Os testes de integração usam PostgreSQL em Testcontainers e aplicam as migrações Flyway.

## Configuração

O Compose local funciona com valores próprios. API_PORT controla a porta publicada, DB_PASSWORD a senha local, CORS_ALLOWED_ORIGINS as origens do navegador e JWT_SECRET a chave em Base64. Sem chave configurada o container gera uma nova ao iniciar e tokens anteriores expiram. Para hospedagem configure uma chave persistente de pelo menos 32 bytes aleatórios e credenciais próprias. Para um administrador inicial configure BOOTSTRAP_ADMIN_EMAIL e BOOTSTRAP_ADMIN_PASSWORD.

## Verificação e entrega

Em outra pasta baixe a bancada do professor, entre em frontend e execute `node serve.mjs`. Abra http://localhost:5173, informe seu nome, o repositório e http://localhost:8090. Execute o ciclo completo e gere o PDF original para o AVA. Publique a tag etapa-final no commit testado.

## Evolução da API

Mudanças incompatíveis de campo, tipo, status ou autorização exigem nova versão principal. A equipe manterá a versão anterior por pelo menos 90 dias após o anúncio no README e no OpenAPI. Ao iniciar uma depreciação, informará as datas e o guia de migração nos cabeçalhos Deprecation, Sunset e Link.

## Operação

O perfil prod emite logs JSON com requestId. O contador servicehub.service_requests.transitions registra o estado de destino das ordens. Consulte /actuator/prometheus com token ADMIN.
