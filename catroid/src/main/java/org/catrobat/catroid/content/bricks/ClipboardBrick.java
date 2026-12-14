package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.view.View;
import android.widget.BaseAdapter; import android.widget.TextView;
import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class ClipboardBrick extends FormulaBrick {
    public ClipboardBrick() { super(); addAllowedBrickField(BrickField.CLIPBOARD, R.id.brick_clipboard_edit_text); }
    public ClipboardBrick(Formula t) { this(); setFormulaWithBrickField(BrickField.CLIPBOARD, t); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createClipboardAction(s, q, getFormulaWithBrickField(BrickField.CLIPBOARD)));
    }
    @Override public View getView(Context c, int id, BaseAdapter a) {
        view = View.inflate(c, R.layout.brick_clipboard, null);
        TextView e = view.findViewById(R.id.brick_clipboard_edit_text);
        getFormulaWithBrickField(BrickField.CLIPBOARD).setTextFieldId(R.id.brick_clipboard_edit_text);
        getFormulaWithBrickField(BrickField.CLIPBOARD).refreshTextField(view);
        e.setOnClickListener(this); return view;
    }
}
