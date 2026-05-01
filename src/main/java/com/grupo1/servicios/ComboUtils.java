package com.grupo1.servicios;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ComboUtils {

    public static class Item {

        private final int id;
        private final String label;

        public Item(int id, String label) {
            this.id = id;
            this.label = label;
        }

        public int getId() {
            return id;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static <T> List<Item> map(List<T> entities, String displayField) {
        List<Item> items = new ArrayList<>();

        if (entities == null) {
            return items;
        }

        for (T entity : entities) {
            try {

                Field idF;
                try {
                    idF = entity.getClass().getDeclaredField("id");
                } catch (NoSuchFieldException e) {
                    idF = entity.getClass().getSuperclass().getDeclaredField("id");
                }
                idF.setAccessible(true);
                int id = ((Number) idF.get(entity)).intValue();

                Field labelF;
                try {
                    labelF = entity.getClass().getDeclaredField(displayField);
                } catch (NoSuchFieldException e) {
                    labelF = entity.getClass().getSuperclass().getDeclaredField(displayField);
                }
                labelF.setAccessible(true);
                String label = String.valueOf(labelF.get(entity));

                items.add(new Item(id, label));

            } catch (Exception e) {
                System.err.println("Error mapeando entidad: " + e.getMessage());
            }
        }

        return items;
    }
}
