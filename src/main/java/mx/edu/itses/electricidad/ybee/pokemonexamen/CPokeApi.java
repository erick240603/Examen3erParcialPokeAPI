package mx.edu.itses.electricidad.ybee.pokemonexamen;

import java.awt.Image;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.*;
import javax.imageio.ImageIO;
import org.json.JSONObject;

public class CPokeApi {
    
    public Object[] BuscarYMostrar(String pokemonBuscado, 
                                JTextField nombre, JTextField peso, 
                                JTextField altura, JTextField experiencia, JLabel foto) {
        
        nombre.setText("");
        peso.setText("");
        altura.setText("");
        experiencia.setText("");
        foto.setIcon(null);

        Object[] datosPokemon = null;

        try {
            URL url = new URL("https://pokeapi.co/api/v2/pokemon/" + pokemonBuscado.toLowerCase());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            
            JSONObject jsonobject = new JSONObject(response.toString());
            
            String nombrePoke = jsonobject.getString("name").toUpperCase();
            int pesoPoke = jsonobject.getInt("weight"); 
            int alturaPoke = jsonobject.getInt("height"); 
            int experienciaPoke = jsonobject.getInt("base_experience"); 
            
            JSONObject sprites = jsonobject.getJSONObject("sprites");
            String urlFoto = sprites.getString("front_default"); 
            
            if (urlFoto != null && !urlFoto.isEmpty()) {
                URL urlImagen = new URL(urlFoto);
                Image imagen = ImageIO.read(urlImagen); 
                ImageIcon icono = new ImageIcon(imagen.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
                foto.setIcon(icono);
            }
            
            nombre.setText(nombrePoke);
            peso.setText(String.valueOf(pesoPoke));
            altura.setText(String.valueOf(alturaPoke));
            experiencia.setText(String.valueOf(experienciaPoke));

            datosPokemon = new Object[]{nombrePoke, pesoPoke, alturaPoke, experienciaPoke};
            DataModel.agregarPokemon(datosPokemon);
            DataModel.setUltimoPokemon(datosPokemon);
            
            
        } catch (java.io.FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: El Pokémon '" + pokemonBuscado + "' no fue encontrado.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al procesar la búsqueda: " + e.getMessage());
        }
        return datosPokemon;
    }
}