package local.i_memo;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

@Service
public class IMemoService {
    @Autowired
    private IMemoRepository iMemoRepository;

    private BiFunction<IMemoForm, IMemoDate, IMemoForm> initForm = (form, iMemoDate) -> {
        form.setNum(null);
        form.setBody("");
        form.setDueDate(iMemoDate.getToday());
        form.setDone("F");
        return form;
    };

    private Function<IMemoDate, List<IMemoEntity>> getIMemoEntityList = iMemoDate -> {
        List<IMemoEntity> iMemoEntityList = iMemoRepository.findAll(Sort.by(Sort.Direction.DESC, "num"));
        iMemoEntityList.forEach(e -> {
            if (e.getDone().equals("F")) {
                long numberOfDays = iMemoDate.getNumberOfDays(e.getDueDate());
                e.setOffsetStatus(2 < numberOfDays ? "0" : (0 <= numberOfDays ? "1" : "9"));
            }
            e.setBody(e.getBody().replace("\n", "<br>").replace(" ", "&nbsp;"));
        });
        return iMemoEntityList;
    };

    public void showIndex(IMemoForm form, Model model) {
        IMemoDate iMemoDate = new IMemoDate();
        form = initForm.apply(form, iMemoDate);
        model.addAttribute("iMemoEntityList", getIMemoEntityList.apply(iMemoDate));
    }

    public void select(IMemoForm form, Model model) {
        Optional<IMemoEntity> aIMemoEntity = iMemoRepository.findById(form.getNum());
        IMemoDate iMemoDate = new IMemoDate();
        if (aIMemoEntity.isPresent()) {
            BeanUtils.copyProperties(aIMemoEntity.get(), form);
        }
        else {
            form = initForm.apply(form, iMemoDate);
        }
        model.addAttribute("iMemoEntityList", getIMemoEntityList.apply(iMemoDate));
    }

    public void save(IMemoForm form, BindingResult result, Model model) {
        if (!result.hasErrors()) {
            form.setBody(form.getBody().replace("\r", ""));
            IMemoEntity iMemoEntity = new IMemoEntity();
            BeanUtils.copyProperties(form, iMemoEntity);
            iMemoRepository.save(iMemoEntity);
        }
    }

    public void delete(IMemoForm form, Model model) {
        iMemoRepository.deleteById(form.getNum());
    }
}
