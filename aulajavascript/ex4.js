function exibirInfoProduto(produto){
    return `Produto: ${produto.nome}, 
    Preço: ${produto.preco.toFixed(2)},
    Estoque: ${produto.estoque} unidade(s).`
    }

  const produto1 = {
    nome: "Notebook",
    preco: 3500.5,
    estoque: 15
  }  

  console.log(exibirInfoProduto(produto1));