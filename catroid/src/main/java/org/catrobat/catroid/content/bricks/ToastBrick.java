package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.view.View;
import android.widget.BaseAdapter; import android.widget.TextView;
import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class ToastBrick extends FormulaBrick {
    public ToastBrick() { super(); addAllowedBrickField(BrickField.TOAST, R.id.brick_toast_edit_text); }
    public ToastBrick(Formula t) { this(); setFormulaWithBrickField(BrickField.TOAST, t); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createToastAction(s, q, getFormulaWithBrickField(BrickField.TOAST)));
    }
    @Override public View getView(Context c, int id, BaseAdapter a) {
        view = View.inflate(c, R.layout.brick_toast, null);
        TextView e = view.findViewById(R.id.brick_toast_edit_text);
        getFormulaWithBrickField(BrickField.TOAST).setTextFieldId(R.id.brick_toast_edit_text);
        getFormulaWithBrickField(BrickField.TOAST).refreshTextField(view);
        e.setOnClickListener(this); return view;
    }
}
