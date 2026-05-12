# language: pt
Funcionalidade: Consulta de centros de doação
  Como usuário do Solidar IO
  Quero consultar centros de doação disponíveis
  Para escolher uma instituição ativa e sustentável para receber meus itens

  Cenário: Listar centros de doação ativos com sucesso
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição GET para "/api/centers"
    Então o status code deve ser 200
    E a resposta deve respeitar o schema "centers-list.schema.json"
    E o corpo da resposta deve conter o campo "data[0].name" com valor "Centro Esperança"

  Cenário: Consultar detalhes de um centro específico com sucesso
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição GET para "/api/centers/lar-sao-francisco"
    Então o status code deve ser 200
    E a resposta deve respeitar o schema "center-detail.schema.json"
    E o corpo da resposta deve conter o campo "name" com valor "Lar São Francisco"

  Cenário: Consultar centro inexistente deve retornar erro controlado
    Dado que a API mock do Solidar IO está disponível
    Quando realizo uma requisição GET para "/api/centers/centro-inexistente"
    Então o status code deve ser 404
    E a resposta deve respeitar o schema "error.schema.json"
    E o corpo da resposta deve conter o campo "error" com valor "NOT_FOUND"
