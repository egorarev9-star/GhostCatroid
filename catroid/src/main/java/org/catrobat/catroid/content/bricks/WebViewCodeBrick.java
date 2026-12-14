package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.widget.BaseAdapter; import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class WebViewCodeBrick extends FormulaBrick {
    public WebViewCodeBrick() { super(); addAllowedBrickField(BrickField.CODE, R.id.brick_webview_code_edit_text); }
    public WebViewCodeBrick(Formula c) { this(); setFormulaWithBrickField(BrickField.CODE, c); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createWebViewCodeAction(s, q, getFormulaWithBrickField(BrickField.CODE)));
    }
    
    @Override
    public int getViewResource() {
        return R.layout.brick_webview_code;
    }

}
