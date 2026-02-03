package com.wf.a05;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor(access=AccessLevel.PRIVATE, force=true)
public class Ingredient {

  @Id
  private String id;
  private String name;
  private Type type;

  public enum Type {
    WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE
  }

  /*
  *  JPA需要实体带有无参的构造器，Lombok的@NoArgsConstructor注解能够帮助我们实现这一点。
  * 但是，我们不想直接使用它，因此将access属性设置为AccessLevel.PRIVATE，从而使其变成private。
  * 因为我们必须要设置final属性，所以将force设置为true，
  * 这样一来，Lombok生成的构造器会将属性设置为默认值，即null、0或者false，具体取决于属性的类型
  *
  * */
}
