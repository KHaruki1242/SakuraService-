package com.sakura.manager; // 自分のパッケージ名に合わせてください

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ←これがaddAttributeを動かすために必要
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SakuraController {
	@Autowired // これでMemberServiceが自動的に使えるようになります
    private MemberService memberService;

    @GetMapping("/")
    public String index(Model model) {
        // Serviceから33名のリストを取得
        List<Member> members = memberService.getAllMembers();
        // HTML側で "memberList" という名前で使えるようにセット
        model.addAttribute("memberList", members);
        return "index";
}
}