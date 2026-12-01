package cn.oyzh.easydameng.dameng.table;

import cn.oyzh.common.object.ObjectComparator;
import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.fx.db.object.DBObject;
import cn.oyzh.fx.db.DBTable;
import javafx.beans.property.SimpleStringProperty;

/**
 * db表
 *
 * @author oyzh
 * @since 2024/01/16
 */
public class DamengTable extends DBObject implements DBTable, ObjectCopier<DamengTable>, ObjectComparator<DamengTable> {

    @Override
    public void copy(DamengTable table) {
        if (table != null) {
            this.copyTable(table);
        }
    }

    @Override
    public boolean compare(DamengTable table) {
        if (table == null) {
            return false;
        }
        if (table == this) {
            return true;
        }
        if (!StringUtil.equals(this.getName(), table.getName())) {
            return false;
        }
        return StringUtil.equals(this.getSchema(), table.getSchema());
    }
}
