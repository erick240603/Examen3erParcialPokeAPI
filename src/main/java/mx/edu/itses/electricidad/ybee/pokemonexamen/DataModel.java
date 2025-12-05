package mx.edu.itses.electricidad.ybee.pokemonexamen; 

import java.util.ArrayList;
import java.util.List;

public class DataModel { 
    
    
    private static List<Object[]> historialPokemones = new ArrayList<>();
    
    private static Object[] ultimoPokemon; 

    
    public static void agregarPokemon(Object[] pokemonData) { 
        historialPokemones.add(pokemonData);
    }
    
    public static Object[] getUltimoPokemon() { // <-- 4. Verifica este método
        return ultimoPokemon;
    }
    
    public static void setUltimoPokemon(Object[] ultimoPokemon) {
        DataModel.ultimoPokemon = ultimoPokemon;
    }

    public static List<Object[]> getHistorialPokemones() {
        return historialPokemones;
    }
}