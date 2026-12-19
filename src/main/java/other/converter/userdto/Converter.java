package other.converter.userdto;

import java.util.List;
import java.util.function.Function;

/**
 * Generic two-way converter. It holds the two conversion functions
 * and offers the same operations (single object or list) for every pair of types.
 *
 * @param <D> DTO type
 * @param <E> entity type
 */
public class Converter<D, E> {

    private final Function<D, E> fromDto;
    private final Function<E, D> fromEntity;

    public Converter(Function<D, E> fromDto, Function<E, D> fromEntity) {
        this.fromDto = fromDto;
        this.fromEntity = fromEntity;
    }

    public E convertFromDto(D dto) {
        return fromDto.apply(dto);
    }

    public D convertFromEntity(E entity) {
        return fromEntity.apply(entity);
    }

    public List<E> createFromDtos(List<D> dtos) {
        return dtos.stream().map(this::convertFromDto).toList();
    }

    public List<D> createFromEntities(List<E> entities) {
        return entities.stream().map(this::convertFromEntity).toList();
    }
}
