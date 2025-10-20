package tech.anarkh.springboot.shardingjdbc.jpa.tenant.db.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;
import tech.anarkh.springboot.shardingjdbc.jpa.tenant.db.entity.BaseEntity;

import java.io.Serializable;

/**
 * @author anarkh
 */
@NoRepositoryBean
public interface IBaseDao<T extends BaseEntity, I extends Serializable>
        extends JpaRepository<T, I>, JpaSpecificationExecutor<T> {
}
