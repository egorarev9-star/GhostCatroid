package org.catrobat.catroid.content.bricks;


import org.catrobat.catroid.R;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;
import org.catrobat.catroid.formulaeditor.Formula;

public class HttpPostBrick extends FormulaBrick {

    public HttpPostBrick() {
        super();
        addAllowedBrickField(BrickField.URL_POST, R.id.brick_http_post_edit_text);
    }

    public HttpPostBrick(Formula url) {
        this();
        setFormulaWithBrickField(BrickField.URL_POST, url);
    }

    @Override
    public void addActionToSequence(Sprite sprite, ScriptSequenceAction sequence) {
        sequence.addAction(sprite.getActionFactory()
                .createHttpPostAction(sprite, sequence, getFormulaWithBrickField(BrickField.URL_POST)));
    }

    
    @Override
    public int getViewResource() {
        return R.layout.brick_http_post;
    }

}
