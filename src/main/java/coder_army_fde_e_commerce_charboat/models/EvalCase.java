package coder_army_fde_e_commerce_charboat.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class EvalCase 
{
    private String id;

    private String question;

    private String expectedAnswer;

    private String expectedBehavior;

    private String expectedTool;

    private String expectedToolArgument;

    private String expectedSource;
}
