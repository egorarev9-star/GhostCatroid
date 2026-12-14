package org.catrobat.catroid.content.actions;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.formulaeditor.Formula;
import org.catrobat.catroid.stage.StageActivity;
public class WebViewCodeAction extends TemporalAction {
    private final Sprite sprite; private final Formula f;
    public WebViewCodeAction(Sprite s, Formula f) { this.sprite = s; this.f = f; }
    @Override protected void update(float p) {
        String v = f.interpretString(sprite.getScope());
        StageActivity.webViewCodeAction(v);
    }
}
