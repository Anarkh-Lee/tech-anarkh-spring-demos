package tech.anarkh.springboot.shardingjdbc.jpa.tables.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import tech.anarkh.springboot.shardingjdbc.jpa.tables.entity.User;
import tech.anarkh.springboot.shardingjdbc.jpa.tables.entity.query.UserQueryBean;

/**
 * @author anarkh
 */
public interface IUserService extends IBaseService<User, Long> {

    /**
     * find by page.
     *
     * @param userQueryBean query
     * @param pageRequest   pageRequest
     * @return page
     */
    Page<User> findPage(UserQueryBean userQueryBean, PageRequest pageRequest);

}
