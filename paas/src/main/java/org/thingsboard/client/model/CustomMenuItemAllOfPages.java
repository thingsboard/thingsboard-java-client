/**
 * Copyright © 2026-2026 ThingsBoard, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.thingsboard.client.model;

import javax.annotation.Generated;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.thingsboard.client.model.CMItemLinkType;
import org.thingsboard.client.model.CMItemType;
import org.thingsboard.client.model.CustomMenuItem;
import org.thingsboard.client.model.DefaultMenuItem;
import org.thingsboard.client.model.DefaultMenuItemAllOfPages;
import org.thingsboard.client.model.HomeMenuItem;
import org.thingsboard.client.model.HomeMenuItemType;
import org.thingsboard.client.model.MenuItemType;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import com.fasterxml.jackson.core.type.TypeReference;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import org.thingsboard.client.ApiClient;
import org.thingsboard.client.JSON;

@Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.20.0")
@JsonDeserialize(using = CustomMenuItemAllOfPages.CustomMenuItemAllOfPagesDeserializer.class)
@JsonSerialize(using = CustomMenuItemAllOfPages.CustomMenuItemAllOfPagesSerializer.class)
public class CustomMenuItemAllOfPages extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(CustomMenuItemAllOfPages.class.getName());

    public static class CustomMenuItemAllOfPagesSerializer extends StdSerializer<CustomMenuItemAllOfPages> {
        public CustomMenuItemAllOfPagesSerializer(Class<CustomMenuItemAllOfPages> t) {
            super(t);
        }

        public CustomMenuItemAllOfPagesSerializer() {
            this(null);
        }

        @Override
        public void serialize(CustomMenuItemAllOfPages value, JsonGenerator jgen, SerializerProvider provider) throws IOException, JsonProcessingException {
            jgen.writeObject(value.getActualInstance());
        }
    }

    public static class CustomMenuItemAllOfPagesDeserializer extends StdDeserializer<CustomMenuItemAllOfPages> {
        public CustomMenuItemAllOfPagesDeserializer() {
            this(CustomMenuItemAllOfPages.class);
        }

        public CustomMenuItemAllOfPagesDeserializer(Class<?> vc) {
            super(vc);
        }

        @Override
        public CustomMenuItemAllOfPages deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
            JsonNode tree = jp.readValueAsTree();
            Object deserialized = null;
            boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
            int match = 0;
            JsonToken token = tree.traverse(jp.getCodec()).nextToken();
            // deserialize CustomMenuItem
            try {
                boolean attemptParsing = true;
                // ensure that we respect type coercion as set on the client ObjectMapper
                if (CustomMenuItem.class.equals(Integer.class) || CustomMenuItem.class.equals(Long.class) || CustomMenuItem.class.equals(Float.class) || CustomMenuItem.class.equals(Double.class) || CustomMenuItem.class.equals(Boolean.class) || CustomMenuItem.class.equals(String.class)) {
                    attemptParsing = typeCoercion;
                    if (!attemptParsing) {
                        attemptParsing |= ((CustomMenuItem.class.equals(Integer.class) || CustomMenuItem.class.equals(Long.class)) && token == JsonToken.VALUE_NUMBER_INT);
                        attemptParsing |= ((CustomMenuItem.class.equals(Float.class) || CustomMenuItem.class.equals(Double.class)) && token == JsonToken.VALUE_NUMBER_FLOAT);
                        attemptParsing |= (CustomMenuItem.class.equals(Boolean.class) && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
                        attemptParsing |= (CustomMenuItem.class.equals(String.class) && token == JsonToken.VALUE_STRING);
                    }
                }
                if (attemptParsing) {
                    deserialized = tree.traverse(jp.getCodec()).readValueAs(CustomMenuItem.class);
                    // TODO: there is no validation against JSON schema constraints
                    // (min, max, enum, pattern...), this does not perform a strict JSON
                    // validation, which means the 'match' count may be higher than it should be.
                    match++;
                    log.log(Level.FINER, "Input data matches schema 'CustomMenuItem'");
                }
            } catch (Exception e) {
                // deserialization failed, continue
                log.log(Level.FINER, "Input data does not match schema 'CustomMenuItem'", e);
            }

            // deserialize DefaultMenuItem
            try {
                boolean attemptParsing = true;
                // ensure that we respect type coercion as set on the client ObjectMapper
                if (DefaultMenuItem.class.equals(Integer.class) || DefaultMenuItem.class.equals(Long.class) || DefaultMenuItem.class.equals(Float.class) || DefaultMenuItem.class.equals(Double.class) || DefaultMenuItem.class.equals(Boolean.class) || DefaultMenuItem.class.equals(String.class)) {
                    attemptParsing = typeCoercion;
                    if (!attemptParsing) {
                        attemptParsing |= ((DefaultMenuItem.class.equals(Integer.class) || DefaultMenuItem.class.equals(Long.class)) && token == JsonToken.VALUE_NUMBER_INT);
                        attemptParsing |= ((DefaultMenuItem.class.equals(Float.class) || DefaultMenuItem.class.equals(Double.class)) && token == JsonToken.VALUE_NUMBER_FLOAT);
                        attemptParsing |= (DefaultMenuItem.class.equals(Boolean.class) && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
                        attemptParsing |= (DefaultMenuItem.class.equals(String.class) && token == JsonToken.VALUE_STRING);
                    }
                }
                if (attemptParsing) {
                    deserialized = tree.traverse(jp.getCodec()).readValueAs(DefaultMenuItem.class);
                    // TODO: there is no validation against JSON schema constraints
                    // (min, max, enum, pattern...), this does not perform a strict JSON
                    // validation, which means the 'match' count may be higher than it should be.
                    match++;
                    log.log(Level.FINER, "Input data matches schema 'DefaultMenuItem'");
                }
            } catch (Exception e) {
                // deserialization failed, continue
                log.log(Level.FINER, "Input data does not match schema 'DefaultMenuItem'", e);
            }

            // deserialize HomeMenuItem
            try {
                boolean attemptParsing = true;
                // ensure that we respect type coercion as set on the client ObjectMapper
                if (HomeMenuItem.class.equals(Integer.class) || HomeMenuItem.class.equals(Long.class) || HomeMenuItem.class.equals(Float.class) || HomeMenuItem.class.equals(Double.class) || HomeMenuItem.class.equals(Boolean.class) || HomeMenuItem.class.equals(String.class)) {
                    attemptParsing = typeCoercion;
                    if (!attemptParsing) {
                        attemptParsing |= ((HomeMenuItem.class.equals(Integer.class) || HomeMenuItem.class.equals(Long.class)) && token == JsonToken.VALUE_NUMBER_INT);
                        attemptParsing |= ((HomeMenuItem.class.equals(Float.class) || HomeMenuItem.class.equals(Double.class)) && token == JsonToken.VALUE_NUMBER_FLOAT);
                        attemptParsing |= (HomeMenuItem.class.equals(Boolean.class) && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
                        attemptParsing |= (HomeMenuItem.class.equals(String.class) && token == JsonToken.VALUE_STRING);
                    }
                }
                if (attemptParsing) {
                    deserialized = tree.traverse(jp.getCodec()).readValueAs(HomeMenuItem.class);
                    // TODO: there is no validation against JSON schema constraints
                    // (min, max, enum, pattern...), this does not perform a strict JSON
                    // validation, which means the 'match' count may be higher than it should be.
                    match++;
                    log.log(Level.FINER, "Input data matches schema 'HomeMenuItem'");
                }
            } catch (Exception e) {
                // deserialization failed, continue
                log.log(Level.FINER, "Input data does not match schema 'HomeMenuItem'", e);
            }

            if (match == 1) {
                CustomMenuItemAllOfPages ret = new CustomMenuItemAllOfPages();
                ret.setActualInstance(deserialized);
                return ret;
            }
            throw new IOException(String.format(java.util.Locale.ROOT, "Failed deserialization for CustomMenuItemAllOfPages: %d classes match result, expected 1", match));
        }

        /**
         * Handle deserialization of the 'null' value.
         */
        @Override
        public CustomMenuItemAllOfPages getNullValue(DeserializationContext ctxt) throws JsonMappingException {
            throw new JsonMappingException(ctxt.getParser(), "CustomMenuItemAllOfPages cannot be null");
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<>();

    public CustomMenuItemAllOfPages() {
        super("oneOf", Boolean.FALSE);
    }

    public CustomMenuItemAllOfPages(CustomMenuItem o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    public CustomMenuItemAllOfPages(DefaultMenuItem o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    public CustomMenuItemAllOfPages(HomeMenuItem o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("CustomMenuItem", CustomMenuItem.class);
        schemas.put("DefaultMenuItem", DefaultMenuItem.class);
        schemas.put("HomeMenuItem", HomeMenuItem.class);
        JSON.registerDescendants(CustomMenuItemAllOfPages.class, Collections.unmodifiableMap(schemas));
        // Initialize and register the discriminator mappings.
        Map<String, Class<?>> mappings = new HashMap<String, Class<?>>();
        mappings.put("CUSTOM", CustomMenuItem.class);
        mappings.put("DEFAULT", DefaultMenuItem.class);
        mappings.put("HOME", HomeMenuItem.class);
        mappings.put("CustomMenuItem_allOf_pages", CustomMenuItemAllOfPages.class);
        JSON.registerDiscriminator(CustomMenuItemAllOfPages.class, "type", mappings);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return CustomMenuItemAllOfPages.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * CustomMenuItem, DefaultMenuItem, HomeMenuItem
     *
     * It could be an instance of the 'oneOf' schemas.
     * The oneOf child schemas may themselves be a composed schema (allOf, anyOf, oneOf).
     */
    @Override
    public void setActualInstance(Object instance) {
        if (JSON.isInstanceOf(CustomMenuItem.class, instance, new HashSet<Class<?>>())) {
            super.setActualInstance(instance);
            return;
        }

        if (JSON.isInstanceOf(DefaultMenuItem.class, instance, new HashSet<Class<?>>())) {
            super.setActualInstance(instance);
            return;
        }

        if (JSON.isInstanceOf(HomeMenuItem.class, instance, new HashSet<Class<?>>())) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be CustomMenuItem, DefaultMenuItem, HomeMenuItem");
    }

    /**
     * Get the actual instance, which can be the following:
     * CustomMenuItem, DefaultMenuItem, HomeMenuItem
     *
     * @return The actual instance (CustomMenuItem, DefaultMenuItem, HomeMenuItem)
     */
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `CustomMenuItem`. If the actual instance is not `CustomMenuItem`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `CustomMenuItem`
     * @throws ClassCastException if the instance is not `CustomMenuItem`
     */
    public CustomMenuItem getCustomMenuItem() throws ClassCastException {
        return (CustomMenuItem)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DefaultMenuItem`. If the actual instance is not `DefaultMenuItem`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DefaultMenuItem`
     * @throws ClassCastException if the instance is not `DefaultMenuItem`
     */
    public DefaultMenuItem getDefaultMenuItem() throws ClassCastException {
        return (DefaultMenuItem)super.getActualInstance();
    }

    /**
     * Get the actual instance of `HomeMenuItem`. If the actual instance is not `HomeMenuItem`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `HomeMenuItem`
     * @throws ClassCastException if the instance is not `HomeMenuItem`
     */
    public HomeMenuItem getHomeMenuItem() throws ClassCastException {
        return (HomeMenuItem)super.getActualInstance();
    }



  /**
   * Convert the instance into URL query string.
   *
   * @return URL query string
   */
  public String toUrlQueryString() {
    return toUrlQueryString(null);
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    String suffix = "";
    String containerSuffix = "";
    String containerPrefix = "";
    if (prefix == null) {
      // style=form, explode=true, e.g. /pet?name=cat&type=manx
      prefix = "";
    } else {
      // deepObject style e.g. /pet?id[name]=cat&id[type]=manx
      prefix = prefix + "[";
      suffix = "]";
      containerSuffix = "]";
      containerPrefix = "[";
    }

    StringJoiner joiner = new StringJoiner("&");

    if (getActualInstance() instanceof CustomMenuItem) {
        if (getActualInstance() != null) {
          joiner.add(((CustomMenuItem)getActualInstance()).toUrlQueryString(prefix + "one_of_0" + suffix));
        }
        return joiner.toString();
    }
    if (getActualInstance() instanceof DefaultMenuItem) {
        if (getActualInstance() != null) {
          joiner.add(((DefaultMenuItem)getActualInstance()).toUrlQueryString(prefix + "one_of_1" + suffix));
        }
        return joiner.toString();
    }
    if (getActualInstance() instanceof HomeMenuItem) {
        if (getActualInstance() != null) {
          joiner.add(((HomeMenuItem)getActualInstance()).toUrlQueryString(prefix + "one_of_2" + suffix));
        }
        return joiner.toString();
    }
    return null;
  }

}

