package coder_army_fde_e_commerce_charboat.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor 
@Getter 
@Setter 
public class JudgeResult 
{
     private int relevance;

    private int correctness;

    private int faithfulness;

    private int helpfulness;

    private int hallucinationFree;

    private String reason;
}
