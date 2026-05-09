package com.rodex.rodex.features.adress.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JpaAddressRepository extends JpaRepository<AddressEntity, Long> {

    /**
     * البحث عن جميع العناوين المرتبطة بمستخدم معين.
     * Spring Data JPA سيفهم تلقائياً أنك تريد البحث بناءً على حقل 'user' 
     * الموجود داخل AddressEntity والوصول للـ 'id' الخاص به.
     */
    List<AddressEntity> findByUserId(Long userId);

    /**
     * البحث عن العنوان الافتراضي لمستخدم معين (إذا كنت تحتاجه لاحقاً).
     */
    List<AddressEntity> findByUserIdAndIsDefaultTrue(Long userId);
}