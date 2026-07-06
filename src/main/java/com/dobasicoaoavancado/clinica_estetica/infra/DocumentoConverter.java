package com.dobasicoaoavancado.clinica_estetica.infra;

import com.dobasicoaoavancado.clinica_estetica.domain.Documento;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

    @Converter(autoApply = true)
    public class DocumentoConverter
            implements AttributeConverter<Documento, String> {

        @Override
        public String convertToDatabaseColumn(Documento documento) {
            if (documento == null) {
                return null;
            }

            return documento.getValor();
        }

        @Override
        public Documento convertToEntityAttribute(String valor) {

            if (valor == null) {
                return null;
            }

            return new Documento(valor);
        }
    }

