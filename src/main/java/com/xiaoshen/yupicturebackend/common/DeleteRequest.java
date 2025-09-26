package com.xiaoshen.yupicturebackend.common;

import lombok.Data;
import java.io.Serializable;

/**
 * @Author: xiaoshen
 * @Date: 2023/2/27 17:09
 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
