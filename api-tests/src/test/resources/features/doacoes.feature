# language: pt
Funcionalidade: Registro e consulta de doações
  Como usuário do Solidar IO
  Quero registrar e consultar minhas doações
  Para acompanhar a destinação dos itens e o impacto ESG gerado

  Cenário: Registrar uma doação válida com sucesso
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição POST para "/api/donations" com o corpo:
      """
      {
        "donorId": "1",
        "centerId": "lar-sao-francisco",
        "items": ["Alimentos não perecíveis", "Produtos de limpeza"]
      }
      """
    Então o status code deve ser 201
    E a resposta deve respeitar o schema "donation-created.schema.json"
    E o corpo da resposta deve conter o campo "status" com valor "RECEBIDA"
    E o corpo da resposta deve conter o campo "esgImpact"

  Cenário: Bloquear uma doação inválida sem itens
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição POST para "/api/donations" com o corpo:
      """
      {
        "donorId": "1",
        "centerId": "lar-sao-francisco",
        "items": []
      }
      """
    Então o status code deve ser 400
    E a resposta deve respeitar o schema "error.schema.json"
    E o corpo da resposta deve conter o campo "error" com valor "INVALID_DONATION"

  Cenário: Consultar histórico de doações do usuário
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição GET para "/api/donations/user/1"
    Então o status code deve ser 200
    E a resposta deve respeitar o schema "donations-history.schema.json"
    E o corpo da resposta deve conter o campo "data[0].centerName" com valor "Lar São Francisco"
