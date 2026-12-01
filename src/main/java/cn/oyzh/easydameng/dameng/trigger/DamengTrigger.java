package cn.oyzh.easydameng.dameng.trigger;

import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.fx.db.object.DBObject;
import cn.oyzh.fx.db.DBTrigger;

/**
 * db表触发器
 *
 * @author oyzh
 * @since 2024/07/10
 */
public class DamengTrigger extends DBObject implements DBTrigger, ObjectCopier<DamengTrigger> {

    @Override
    public void copy(DamengTrigger t1) {
        if (t1 != null) {
            this.copyTrigger(t1);
        }
    }
}
