package com.example.demo.dto;

import com.example.demo.entity.Character;
import com.example.demo.entity.OwnedCharacter;

public class CharacterDisplayDto {
    private String characterId;
    private int level;
    private int hitpoint;
    private int strength;
    private boolean rock;
    private String cutinpicture;
    private String name;
	private String charactername;

    public CharacterDisplayDto(OwnedCharacter oc, Character c) {
        this.characterId = oc.getOwnedcharacter();
        this.level = oc.getLevel();
        this.hitpoint = oc.getHitpoint();
        this.strength = oc.getStrength();
        this.rock = oc.isRock();

        if (c != null) {
            this.cutinpicture = c.getCutinpicture();
            this.name = c.getCharactername();
        }
        
    }
    public CharacterDisplayDto(Character c) {
        if (c != null) {
            this.characterId = String.valueOf(c.getCharacterid());
            this.charactername = c.getCharactername();
            this.cutinpicture = c.getCutinpicture();
            this.level = c.getLevel();
            this.hitpoint = c.getInitialhp(); // 初期HPを使う場合
            this.strength = c.getInitialstrength(); // 初期STRを使う場合
            this.rock = false; // 編成枠から生成する場合は未ロック扱い
        }
    }

    // --- Getter / Setter ---
    public String getCharacterId() { return characterId; }
    public void setCharacterId(String characterId) { this.characterId = characterId; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getHitpoint() { return hitpoint; }
    public void setHitpoint(int hitpoint) { this.hitpoint = hitpoint; }

    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }

    public boolean isRock() { return rock; }
    public void setRock(boolean rock) { this.rock = rock; }

    public String getCutinpicture() { return cutinpicture; }
    public void setCutinpicture(String cutinpicture) { this.cutinpicture = cutinpicture; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
