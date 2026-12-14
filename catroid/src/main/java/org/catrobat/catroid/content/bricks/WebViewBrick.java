package org.catrobat.catroid.content.bricks;


import org.catrobat.catroid.R;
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
    public int getViewResource() {
        return R.layout.brick_webview;
    }

}
