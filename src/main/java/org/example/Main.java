package org.example;

import org.example.Modelos.Pokemon;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pokemon objeto = new Pokemon(1,"pikachu", "peluche",1.000, "electrico","pikapika" ) ;
        Pokemon objetoDos = new Pokemon();

        Pokemon objetoTres = new Pokemon();
        objetoTres.setId(1);
        objetoTres.setNombre("greninja");
        objetoTres.setTipo("peluche");
        objetoTres.setPrecio(2.000);
        objetoTres.setTipoPokemon("agua");
        objetoTres.setDescripcion("amigo de ash");
        }
    }
