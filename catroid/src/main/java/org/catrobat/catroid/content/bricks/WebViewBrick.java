package org.catrobat.catroid.content.bricks;

import android.content.Context;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.catrobat.catroid.R;
import org.catrobat.catroid.content.bricks.BrickViewProvider;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;

public class WebViewBrick extends FormulaBrick {

    public WebViewBrick() {
        super();
        addAllowedBrickField(BrickField.URL, R.id.brick_webview_edit_text);
    }

    public WebViewBrick(Formula url) {
        this();
        setFormulaWithBrickField(BrickField.URL, url);
    }

    @Override
    public void addActionToSequence(Sprite sprite, ScriptSequenceAction sequence) {
        sequence.addAction(sprite.getActionFactory()
                .createWebViewAction(sprite, sequence, getFormulaWithBrickField(BrickField.URL)));
    }

    @Override
    public View getView(Context context, int brickId, BaseAdapter baseAdapter) {
        view = View.inflate(context, R.layout.brick_webview, null);
                TextView edit = view.findViewById(R.id.brick_webview_edit_text);
        getFormulaWithBrickField(BrickField.URL).setTextFieldId(R.id.brick_webview_edit_text);
        getFormulaWithBrickField(BrickField.URL).refreshTextField(view);
        edit.setOnClickListener(this);
        return view;
    }
}
