 
package api.ArmonizacionCatastral.Model.Persona;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
 import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;

 
public class DescTipzonDeserializer extends JsonDeserializer<String>{

    @Override
    public String deserialize(JsonParser jsonParser, DeserializationContext dc) throws IOException, JacksonException {
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);

        if (node.isObject()) {
            // Si es un objeto, puede tener un valor en el campo "$"
            JsonNode valueNode = node.get("$");
            if (valueNode != null) {
                return valueNode.asText();
            }
            // Si no tiene un valor en el campo "$", retornamos null
            return null;
        } else if (node.isTextual()) {
            // Si es una cadena de texto, la retornamos directamente
            return node.asText();
        }

        // Si el nodo es null o de otro tipo, retornamos null
        return null;
    }
    
}
