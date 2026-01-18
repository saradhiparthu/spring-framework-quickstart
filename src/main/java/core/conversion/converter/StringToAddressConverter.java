package core.conversion.converter;

import core.conversion.model.Address;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToAddressConverter implements Converter<String, Address> {

    @Override
    public Address convert(String source) {
        if (source == null || !source.contains(",")) {
            throw new IllegalArgumentException("Invalid address format. Expected format: 'Street, City'");
        }
        String[] parts = source.split(",");
        return new Address(parts[0].trim(), parts[1].trim());
    }
}

