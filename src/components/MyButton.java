package components;

import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.AudioClip;

public class MyButton extends Button {
	public static final String HOVER_SFX = "sfx/hover.wav";
	public static final String SELECT_SFX = "sfx/select.wav";
	
	public MyButton(String text) {
		super(text);
		
		AudioClip hoverSound = new AudioClip(ClassLoader.getSystemResource(HOVER_SFX).toExternalForm());
		
		addEventHandler(MouseEvent.MOUSE_ENTERED, (e) -> {
			setCursor(Cursor.HAND);
			hoverSound.play();
		});
		
		AudioClip selectSound = new AudioClip(ClassLoader.getSystemResource(SELECT_SFX).toExternalForm());
		
		addEventHandler(MouseEvent.MOUSE_CLICKED, (e) -> {
			selectSound.play();
		});
	}
}
