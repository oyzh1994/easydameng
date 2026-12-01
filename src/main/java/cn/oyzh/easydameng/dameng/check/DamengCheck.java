package cn.oyzh.easydameng.dameng.check;

import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.fx.db.DBCheck;
import cn.oyzh.fx.db.object.DBObject;

/**
 * 达梦检查约束对象
 *
 * @author oyzh
 * @since 2024/09/11
 */
public class DamengCheck extends DBObject implements DBCheck, ObjectCopier<DamengCheck> {

    /**
     * 构造检查约束对象
     */
    public DamengCheck() {

    }

    /**
     * 构造检查约束对象
     *
     * @param name 检查约束名称
     */
    public DamengCheck(String name) {
        this.setName(name);
    }

    @Override
    public void copy(DamengCheck check) {
        if (check != null) {
            this.copyCheck(check);
        }
    }
}
