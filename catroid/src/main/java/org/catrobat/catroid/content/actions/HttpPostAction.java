package org.catrobat.catroid.content.actions;

import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.formulaeditor.Formula;
import org.catrobat.catroid.stage.StageActivity;

public class HttpPostAction extends TemporalAction {
    private final Sprite sprite;
    private final Formula urlFormula;

    public HttpPostAction(Sprite sprite, Formula urlFormula) {
        this.sprite = sprite;
        this.urlFormula = urlFormula;
    }

    @Override
    protected void update(float percent) {
        String url = urlFormula.interpretString(sprite.getScope());
        StageActivity.sendHttpPost(url);
    }
}
