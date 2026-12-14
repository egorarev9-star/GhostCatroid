package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.widget.BaseAdapter; import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class ClipboardBrick extends FormulaBrick {
    public ClipboardBrick() { super(); addAllowedBrickField(BrickField.CLIPBOARD, R.id.brick_clipboard_edit_text); }
    public ClipboardBrick(Formula t) { this(); setFormulaWithBrickField(BrickField.CLIPBOARD, t); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createClipboardAction(s, q, getFormulaWithBrickField(BrickField.CLIPBOARD)));
    }
    
    @Override
    public int getViewResource() {
        return R.layout.brick_clipboard;
    }

}
