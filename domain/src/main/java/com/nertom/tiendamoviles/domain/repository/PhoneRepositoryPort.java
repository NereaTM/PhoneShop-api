package com.nertom.tiendamoviles.domain.repository;

import com.nertom.tiendamoviles.domain.entity.PageResult;
import com.nertom.tiendamoviles.domain.entity.Phone;
import java.util.List;

/**
 * PUERTO SALIDA - para acceder a los teléfonos
 */
public interface PhoneRepositoryPort {

    /**
     * @param page número de página
     * @param size elementos por página
     * @return página de todos los teléfonos
     */
    PageResult<Phone> findAll(int page, int size);

    /**
     * @param search busca por nombre o marca
     * @param page número de página
     * @param size elementos por página
     * @return página de teléfonos que coinciden con nombre/marca indicados
     */
    PageResult<Phone> search(String search, int page, int size);

    /**
     * @param id
     * @return el teléfono si existe, o null si no
     */
    Phone findById(String id);

    /**
     * @param brand
     * @return teléfonos de esa marca, o vacía si no
     */
    List<Phone> findByBrand(String brand);

    /**
     * @param phone
     * @return true si el teléfono se ha creado
     */
    boolean createPhone(Phone phone);

    /**
     * @param phone (datos básicos + specs)
     * @return true si el teléfono se ha actualizado
     */
    boolean updatePhone(Phone phone);

    /**
     * @param id
     * @return true si el teléfono existía y se ha eliminado, false si no existía
     */
    boolean deletePhone(String id);
}
