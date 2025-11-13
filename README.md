# Envio Rápido API – Cadastro e Cálculo de Frete via APIs Externas :package:

Projeto Spring Boot para cálculo de envios e fretes via integração com Melhor Envio e validação de CEP via ViaCep.


## :gear: Funcionalidades 

- Cadastro de envios com validação de CEP
- Informações do frete(PAC, SEDEX) em tempo real via Melhor Envio
- Persistência de dados
- Tratamento de erros

## :pencil2: Como executar (How-to) 

 1. Clona o repositório
 2. Configure o **"application.properties"** com o seu usuário e senha do MySQL 
 3. Rode o programa e entre no [link](http://localhost:8080/swagger-ui/index.html)
 4. Registre e autentique o seu usuário.
 5. Pegue o token de retorno e use como **Bearer Token** no Swagger.
 6. Crie o seu primeiro envio e teste os diversos endpoints!


## :hammer_and_wrench: Ferramentas e Tecnologias utilizadas 

 - Java 21 :coffee:
 - Spring Boot 3.5.7 :seedling:
 - Spring Data JPA (persistência) :floppy_disk:
 - MySQL (banco de dados relacional) :card_file_box:
 - RestTemplate (integração HTTP) :globe_with_meridians:
 - Spring Security + OAuth2 Resource Server (autorização e autenticação) :lock_with_ink_pen:
 - SpringDoc OpenAPI (Swagger UI) (documentação dos endpoints):page_facing_up:
 - Maven(build e dependencias) :toolbox:
 - Lombok :star2:
 - APIs externas: 
	 - [ViaCEP](https://viacep.com.br/) (validação de CEP) :link:
	 - [Melhor Envio](https://sandbox.melhorenvio.com.br/api/v2/me/shipment/calculate) (cálculo de frete) :link:

## :clipboard: Requisitos 

- Java 21
- Maven 3.8+
- MySQL
- IDE ( IntelliJ, Eclipse)

#### :curry: Desenvolvido por  Amanda Nobre 