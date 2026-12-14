package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.widget.BaseAdapter; import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class ToastBrick extends FormulaBrick {
    public ToastBrick() { super(); addAllowedBrickField(BrickField.TOAST, R.id.brick_toast_edit_text); }
    public ToastBrick(Formula t) { this(); setFormulaWithBrickField(BrickField.TOAST, t); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createToastAction(s, q, getFormulaWithBrickField(BrickField.TOAST)));
    }
    
    @Override
    public int getViewResource() {
        return R.layout.brick_toast;
    }

}
