package coder_army_fde_e_commerce_charboat;

import org.springframework.web.bind.annotation.RestController;

import coder_army_fde_e_commerce_charboat.models.AgentResponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController 
public class SupportController 
{
    private final SupportService supportService;

    public SupportController(SupportService supportService)
    {
        this.supportService=supportService;
    }
    
    @PostMapping("/chat")
    public AgentResponse chat(@RequestParam String message) 
    {
       return supportService.chat(message);
    }
}
