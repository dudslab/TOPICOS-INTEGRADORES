const numeros = [1,2,3,4,5];

numeros.forEach((num,index)=> {
    console.log('Numero: ${num} endereco: ${index}');});

const numeros2 = [10.7,30,15,50];
consta maioQue15 = numeros2.filter(num => num > 15);
console.log(numeros2);
console.log (maioQue15);

//entender o uso do filter

const dobrados = numeros.map(num => num*2);
console.log(numeros2);
console.log(dobrados);

//ver os numeros dobrados
-= Aula 1505 =-

>Entrar no seu editor de código e criar a pasta aula1505JavaScript

-= Códigos =-

>Use ctrl+shift+' para abrir o terminal
>Rode o comando touch aula_Ex06.js

//Exemplo 1
/*
const numeros = [1,2,3,4,5];
numeros.forEachs((num,index)=> {
    console.log(`Numero: ${num}endereco: ${index}`);
});
*/

//Exemplo 2
/*
const numeros2 = [10,7,30,15,50];
const maiorQue15 = numeros2.Filter(num => num >= 15);
console.log(numeros2);
console.log(maiorQue15);
*/
/*
const dobrados = numeros2.map(num => num * 2);
console.log(numeros2);
console.log(dobrados);
*/

//Exemplo 3
/*
const numeros3 = [5,10,15,20];
const maiorQue10 = numeros3.find(num => num >10);
console.log(maiorQue10);
*/

//Exemplo 4

/*
const numeros4 = [10,20,30,40];
const todosMaioresQue8 = numeros4.every(num => num >8);
console.log(todosMaioresQue8);
*/

//Exemplo 5
/*
const numeros5 = [5,8,9,10,12];
const existeMaiorQue10 = numeros5.some(num => 10);
console.log(existeMaiorQue10);
*/

//Exemplo 6
/*
const numeros6 = [1,2,3,4,5];
const soma = numeros6.reduce((acumulador, atual) => acumulador + atual,1);
console.log(soma);
*/


exemplo 7

for off imprime a sequencia dos elementos
Lê o conteúdo de um arquivo de texto linha por linha.

//Exemplo 7

/*
const cores = ['vermelho', 'verde', 'azul'];
for(const cor of cores){
    console.log(cor);
}
*/

/*
const pessoa = {
    nome: "Rafael",
    idade: 35,
    profissao: "aluno"
};
for(const chave in pessoa){
    console.log(`${chave}: ${pessoa[chave]}`);
}
*/

 //Exemplo 8
/*
const mapa = new Map();
mapa.set('nome', 'Rafael');
mapa.set('idade', '35');

console.log(mapa.get('nome'));
console.log(mapa.has('idade'));
*/

/*
const objt = {id:1};
const weakmap = new WeakMap();
weakmap.set(objt, 'valor associado a chave');
console.log(weakmap.get(objt));
*/
//Exemplo 8
/*
const mapa = new Map();
mapa.set('nome', 'Rafael');
mapa.set('idade', '35');

console.log(mapa.get('nome'));
console.log(mapa.has('idade'));
*/

/*
const objt = {id:1};
const weakmap = new WeakMap();
weakmap.set(objt, 'valor associado a chave');
console.log(weakmap.get(objt));
*/

/*
const conjunto = new Set();
conjunto.add(1);
conjunto.add(2);
conjunto.add(3);
console.log(conjunto);
*/
/*
const weakSet = new WeakSet();
const obj1 = {id:1};
const obj2 = {id:2};
const obj3 = {id:3};
weakSet.add(obj1);
weakSet.add(obj2);
weakSet.add(obj3);
console.log(weakSet.has(obj1));
console.log(weakSet.has(obj2));
console.log(weakSet.has(obj3));
*/

