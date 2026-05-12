# language: pt
Funcionalidade: Gestão de transportes de doações
  Como usuário do Solidar IO
  Quero solicitar e acompanhar o transporte das doações
  Para garantir rastreabilidade, governança e eficiência logística

  Cenário: Criar uma solicitação de transporte válida
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição POST para "/api/transports" com o corpo:
      """
      {
        "donationId": "DON-1001",
        "pickupAddress": "Rua das Flores, 123 - Centro",
        "destinationCenterId": "lar-sao-francisco"
      }
      """
    Então o status code deve ser 201
    E a resposta deve respeitar o schema "transport-created.schema.json"
    E o corpo da resposta deve conter o campo "status" com valor "AGUARDANDO_COLETA"

  Cenário: Impedir solicitação de transporte sem endereço de coleta
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição POST para "/api/transports" com o corpo:
      """
      {
        "donationId": "DON-1001"
      }
      """
    Então o status code deve ser 400
    E a resposta deve respeitar o schema "error.schema.json"
    E o corpo da resposta deve conter o campo "error" com valor "INVALID_TRANSPORT"

  Cenário: Consultar transportes ativos
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição GET para "/api/transports/active"
    Então o status code deve ser 200
    E a resposta deve respeitar o schema "transports-active.schema.json"
    E o corpo da resposta deve conter o campo "data[0].status" com valor "AGUARDANDO_COLETA"
