package org.capten.live.domain.vo;

import java.math.BigDecimal;

/**
 * User VO for view display
 */
public class UsersVo {
    private Integer id;
    private String username;
    private BigDecimal money;
    private BigDecimal stars;
    private BigDecimal usedStars;
    private String avatar;
    private Integer level;
    private Long experience;
    private BigDecimal saveMoney;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public BigDecimal getStars() {
        return stars;
    }

    public void setStars(BigDecimal stars) {
        this.stars = stars;
    }

    public BigDecimal getUsedStars() {
        return usedStars;
    }

    public void setUsedStars(BigDecimal usedStars) {
        this.usedStars = usedStars;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Long getExperience() {
        return experience;
    }

    public void setExperience(Long experience) {
        this.experience = experience;
    }

    public BigDecimal getSaveMoney() {
        return saveMoney;
    }

    public void setSaveMoney(BigDecimal saveMoney) {
        this.saveMoney = saveMoney;
    }
}
