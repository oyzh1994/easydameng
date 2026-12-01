package cn.oyzh.easydameng.dameng.view;

import cn.oyzh.common.object.ObjectComparator;
import cn.oyzh.common.object.ObjectCopier;
import cn.oyzh.common.util.CollectionUtil;
import cn.oyzh.common.util.StringUtil;
import cn.oyzh.easydameng.dameng.column.DamengColumn;
import cn.oyzh.easydameng.dameng.column.DamengColumns;
import cn.oyzh.fx.db.DBView;
import cn.oyzh.fx.db.column.DBColumns;
import cn.oyzh.fx.db.object.DBObject;

import java.util.Collections;
import java.util.List;

/**
 * db视图
 *
 * @author oyzh
 * @since 2024/06/28
 */
public class DamengView extends DBObject implements DBView, ObjectCopier<DamengView>, ObjectComparator<DamengView> {

    @Override
    public void copy(DamengView f) {
        if (f != null) {
            this.setComment(f.getComment());
            this.setColumns(f.getColumns());
            this.setUpdatable(f.isUpdatable());
            this.setDefinition(f.getDefinition());
            this.setSecurityType(f.getSecurityType());
        }
    }

    @Override
    public boolean compare(DamengView view) {
        if (view == null) {
            return false;
        }
        if (view == this) {
            return true;
        }
        if (!StringUtil.equals(this.getName(), view.getName())) {
            return false;
        }
        return StringUtil.equals(this.getSchema(), view.getSchema());
    }

    @Override
    public DamengColumns newColumns() {
        return new DamengColumns();
    }
}
