/*
 * Catroid: An on-device visual programming system for Android devices
 * Copyright (C) 2010-2026 The Catrobat Team
 * (<http://developer.catrobat.org/credits>)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * An additional term exception under section 7 of the GNU Affero
 * General Public License, version 3, is available at
 * http://developer.catrobat.org/license_additional_term
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.catrobat.catroid.content.bricks;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;

import org.catrobat.catroid.content.Script;
import org.catrobat.catroid.content.Sprite;
import org.catrobat.catroid.content.actions.ScriptSequenceAction;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

import androidx.annotation.IntDef;

public interface Brick extends Serializable, Cloneable {

	interface FormulaField extends Serializable {
	}

	enum BrickField implements FormulaField {COLOR,
        COLOR_CHANGE,
        BRIGHTNESS,
        BRIGHTNESS_CHANGE,
        X_POSITION,
        Y_POSITION,
        X_POSITION_CHANGE,
        Y_POSITION_CHANGE,
        TRANSPARENCY,
        TRANSPARENCY_CHANGE,
        SIZE,
        SIZE_CHANGE,
        VOLUME,
        VOLUME_CHANGE,
        X_DESTINATION,
        Y_DESTINATION,
        STEPS,
        DURATION_IN_SECONDS,
        DEGREES,
        TURN_RIGHT_DEGREES,
        TURN_LEFT_DEGREES,
        TIME_TO_WAIT_IN_SECONDS,
        VARIABLE,
        VARIABLE_CHANGE,
        WEB_REQUEST,
        LOOK_REQUEST,
        LOOK_NEW,
        LOOK_COPY,
        BACKGROUND_REQUEST,
        WRITE_FILENAME,
        READ_FILENAME,
        TEMPO,
        HORIZONTAL_FLEXIBILITY,
        VERTICAL_FLEXIBILITY,
        TEMPO_CHANGE,
        BEATS_TO_PAUSE,
        NOTE_TO_PLAY,
        BEATS_TO_PLAY_NOTE,
        OPEN_URL,
        PLAY_DRUM,
        PLAY_SOUND_AT,
        PEN_SIZE,
        PEN_COLOR_RED,
        PEN_COLOR_GREEN,
        PEN_COLOR_BLUE,
        IF_CONDITION,
        TIMES_TO_REPEAT,
        FOR_LOOP_FROM,
        FOR_LOOP_TO,
        VIBRATE_DURATION_IN_SECONDS,
        USER_BRICK,
        NOTE,
        SPEAK,
        SHOWTEXT,
        STRING,
        ROTATION_STYLE,
        REPEAT_UNTIL_CONDITION,
        ASK_QUESTION,
        NFC_NDEF_MESSAGE,
        ASK_SPEECH_QUESTION,
        LOOK_INDEX,
        BACKGROUND_INDEX,
        BACKGROUND_WAIT_INDEX,
        REPORT_BRICK,
        LEGO_NXT_SPEED,
        LEGO_NXT_DEGREES,
        LEGO_NXT_FREQUENCY,
        LEGO_NXT_DURATION_IN_SECONDS,
        LEGO_EV3_FREQUENCY,
        LEGO_EV3_DURATION_IN_SECONDS,
        LEGO_EV3_VOLUME,
        LEGO_EV3_SPEED,
        LEGO_EV3_POWER,
        LEGO_EV3_PERIOD_IN_SECONDS,
        LEGO_EV3_DEGREES,
        DRONE_TIME_TO_FLY_IN_SECONDS,
        LIST_ADD_ITEM,
        LIST_DELETE_ITEM,
        INSERT_ITEM_INTO_USERLIST_VALUE,
        INSERT_ITEM_INTO_USERLIST_INDEX,
        REPLACE_ITEM_IN_USERLIST_VALUE,
        REPLACE_ITEM_IN_USERLIST_INDEX,
        DRONE_POWER_IN_PERCENT,
        DRONE_ALTITUDE_LIMIT,
        DRONE_VERTICAL_SPEED_MAX,
        DRONE_ROTATION_MAX,
        DRONE_TILT_ANGLE,
        JUMPING_SUMO_SPEED,
        JUMPING_SUMO_TIME_TO_DRIVE_IN_SECONDS,
        JUMPING_SUMO_VOLUME,
        JUMPING_SUMO_ROTATE,
        PHIRO_SPEED,
        PHIRO_DURATION_IN_SECONDS,
        PHIRO_LIGHT_RED,
        PHIRO_LIGHT_GREEN,
        PHIRO_LIGHT_BLUE,
        PHYSICS_BOUNCE_FACTOR,
        PHYSICS_FRICTION,
        PHYSICS_GRAVITY_X,
        PHYSICS_GRAVITY_Y,
        PHYSICS_MASS,
        PHYSICS_VELOCITY_X,
        PHYSICS_VELOCITY_Y,
        PHYSICS_TURN_LEFT_SPEED,
        PHYSICS_TURN_RIGHT_SPEED,
        ARDUINO_ANALOG_PIN_VALUE,
        ARDUINO_ANALOG_PIN_NUMBER,
        ARDUINO_DIGITAL_PIN_VALUE,
        ARDUINO_DIGITAL_PIN_NUMBER,
        RASPI_DIGITAL_PIN_VALUE,
        RASPI_DIGITAL_PIN_NUMBER,
        RASPI_PWM_PERCENTAGE,
        RASPI_PWM_FREQUENCY,
        EMBROIDERY_LENGTH,
        ZIGZAG_EMBROIDERY_LENGTH,
        ZIGZAG_EMBROIDERY_WIDTH,
        THREAD_COLOR,
        STORE_CSV_INTO_USERLIST_COLUMN,
        STORE_CSV_INTO_USERLIST_CSV,
        ASSERT_EQUALS_EXPECTED,
        ASSERT_EQUALS_ACTUAL,
        ASSERT_LOOP_ACTUAL,
        EXPECTS_STRING_VALUE,
        ASSERT_LISTS_EXPECTED,
        ASSERT_LISTS_ACTUAL,
        FOR_ITEM_IN_USERLIST_LIST,
        FOR_ITEM_IN_USERLIST_VARIABLE,
        EXPECTS_USERLIST,
        SOURCE,
        TEXT_TO_SPEECH,
        BLUETOOTH_LEGO_NXT,
        PHYSICS,
        FACE_DETECTION,
        BLUETOOTH_SENSORS_ARDUINO,
        SOCKET_RASPI,
        CAMERA_FLASH,
        VIBRATION,
        BLUETOOTH_PHIRO,
        CAMERA_BACK,
        CAMERA_FRONT,
        SENSOR_ACCELERATION,
        SENSOR_INCLINATION,
        SENSOR_COMPASS,
        NFC_ADAPTER,
        VIDEO,
        SENSOR_GPS,
        COLLISION,
        BLUETOOTH_LEGO_EV3,
        NETWORK_CONNECTION,
        CAST_REQUIRED,
        MICROPHONE,
        STORAGE_WRITE,
        STORAGE_READ,
        SPEECH_RECOGNITION,
        TEXT_DETECTION,
        POSE_DETECTION,
        OBJECT_DETECTION,
        BLUETOOTH_MULTIPLAYER,
        FACE_NAME_DETECTION,
        FACE_NAME_TRAINING,
        UUID,
        URL,
        URL_POST,
        CODE,
        TOAST,
        CLIPBOARD
    }
