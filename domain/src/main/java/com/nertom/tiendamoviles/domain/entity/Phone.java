package com.nertom.tiendamoviles.domain.entity;

import com.nertom.tiendamoviles.domain.exception.ColorOptionNotFoundException;
import com.nertom.tiendamoviles.domain.exception.StorageOptionNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import lombok.Builder;
import lombok.Value;

/**
 * Entidad de dominio de un teléfono
 */
@Value
@Builder(toBuilder = true)
public class Phone {
    String id;
    String brand;
    String name;
    String description;
    BigDecimal basePrice;
    BigDecimal rating;
    String imageUrl;
    Specs specs;
    List<ColorOption> colorOptions;
    List<StorageOption> storageOptions;

    public BigDecimal calculatePriceByStorage(final String capacity) {
        if (capacity == null) {
            return this.basePrice;
        }
        if (this.storageOptions != null) {
            for (final StorageOption option : this.storageOptions) {
                if (capacity.equals(option.getCapacity())) {
                    return option.getPrice();
                }
            }
        }
        throw new StorageOptionNotFoundException(this.id, capacity);
    }

    public ColorOption findColorOption(final String colorName) {
        if (this.colorOptions != null) {
            for (final ColorOption option : this.colorOptions) {
                if (colorName.equals(option.getName())) {
                    return option;
                }
            }
        }
        throw new ColorOptionNotFoundException(this.id, colorName);
    }

    public StorageOption findStorageOption(final String capacity) {
        if (this.storageOptions != null) {
            for (final StorageOption option : this.storageOptions) {
                if (capacity.equals(option.getCapacity())) {
                    return option;
                }
            }
        }
        throw new StorageOptionNotFoundException(this.id, capacity);
    }
}
