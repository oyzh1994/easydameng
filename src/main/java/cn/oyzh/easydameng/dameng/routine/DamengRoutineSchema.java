package cn.oyzh.easydameng.dameng.routine;

import cn.oyzh.common.object.ObjectComparator;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.fx.db.DBRoutineSchema;
import cn.oyzh.fx.db.object.DBObject;
import javafx.beans.property.SimpleStringProperty;

import java.util.List;

/**
 * 达梦数据库程序基础对象
 *
 * @author oyzh
 * @since 2024/06/28
 */
public class DamengRoutineSchema extends DBObject implements DBRoutineSchema, ObjectComparator<DamengRoutineSchema> {

    /**
     * 参数列表
     */
    private List<DamengRoutineParam> params;

    @Override
    public boolean compare(DamengRoutineSchema routine) {
        if (routine == null) {
            return false;
        }
        if (routine == this) {
            return true;
        }
        if (!StringUtil.equals(this.getSchema(), routine.getSchema())) {
            return false;
        }
        return StringUtil.equals(this.getName(), routine.getName());
    }

    /**
     * 获取参数列表
     *
     * @return 参数列表
     */
    public List<DamengRoutineParam> getParams() {
        return params;
    }

    /**
     * 设置参数列表
     *
     * @param params 参数列表
     */
    public void setParams(List<DamengRoutineParam> params) {
        this.params = params;
    }
}
