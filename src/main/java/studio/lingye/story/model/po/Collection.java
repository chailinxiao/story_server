package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Collection extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    @TableId(value = "collection_id", type = IdType.AUTO)
    private Long collectionId;

}
