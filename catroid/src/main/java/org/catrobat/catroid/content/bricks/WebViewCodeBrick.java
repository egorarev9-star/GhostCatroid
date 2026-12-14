package org.catrobat.catroid.content.bricks;
import android.content.Context; import android.view.View;
import android.widget.BaseAdapter; import android.widget.TextView;
import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;
public class WebViewCodeBrick extends FormulaBrick {
    public WebViewCodeBrick() { super(); addAllowedBrickField(BrickField.CODE, R.id.brick_webview_code_edit_text); }
    public WebViewCodeBrick(Formula c) { this(); setFormulaWithBrickField(BrickField.CODE, c); }
    @Override public void addActionToSequence(Sprite s, ScriptSequenceAction q) {
        q.addAction(s.getActionFactory().createWebViewCodeAction(s, q, getFormulaWithBrickField(BrickField.CODE)));
    }
    @Override public View getView(Context c, int id, BaseAdapter a) {
        view = View.inflate(c, R.layout.brick_webview_code, null);
        TextView e = view.findViewById(R.id.brick_webview_code_edit_text);
        getFormulaWithBrickField(BrickField.CODE).setTextFieldId(R.id.brick_webview_code_edit_text);
        getFormulaWithBrickField(BrickField.CODE).refreshTextField(view);
        e.setOnClickListener(this); return view;
    }
}
