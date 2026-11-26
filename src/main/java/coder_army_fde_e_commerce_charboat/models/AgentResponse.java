package coder_army_fde_e_commerce_charboat.models;

import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
public class AgentResponse 
{
    private String answer;

    private List<String> retrievedDocuments;

    private List<String> toolsUsed;

    private Map<String, String> toolArguments;

    private Map<String, String> toolResults;

    private String context;
}
