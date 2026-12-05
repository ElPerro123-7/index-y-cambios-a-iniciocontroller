package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.pukaraladrillos.dto.ConductorDTO;
import pe.com.pukaraladrillos.entity.ConductorEntity;
import pe.com.pukaraladrillos.entity.TipoDocumentoEntity;
import pe.com.pukaraladrillos.repository.ConductorRepository;
import pe.com.pukaraladrillos.service.ConductorService;

@Service
public class ConductorServiceImpl implements ConductorService {

	private final ConductorRepository repositorio;
	private final ModelMapper modelMapper;

	public ConductorServiceImpl(ConductorRepository repositorio, ModelMapper modelMapper) {
		this.repositorio = repositorio;
		this.modelMapper = modelMapper;
	}

	@Override
	public List<ConductorDTO> findAll() {
		List<ConductorEntity> lista = repositorio.findAll();
		return lista.stream()
				.map(c -> modelMapper.map(c, ConductorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<ConductorDTO> findAllCustom() {
		List<ConductorEntity> lista = repositorio.findAllCustom();
		return lista.stream()
				.map(c -> modelMapper.map(c, ConductorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ConductorDTO findById(Long id) {
		ConductorEntity objCond = repositorio.findById(id).get();
		return modelMapper.map(objCond, ConductorDTO.class);
	}

	@Override
	public ConductorDTO add(ConductorDTO obj) {
		ConductorEntity objCond = modelMapper.map(obj, ConductorEntity.class);
		objCond.setCodigo(null);

		// Agrega FK
		TipoDocumentoEntity documento = new TipoDocumentoEntity();
		documento.setCodigo(obj.getTipodocumento().getCodigo());
		objCond.setTipodocumento(documento);

		return modelMapper.map(repositorio.save(objCond), ConductorDTO.class);
	}

	@Override
	public ConductorDTO update(ConductorDTO obj, Long id) {
		ConductorEntity objCond = repositorio.findById(id).get();

		modelMapper.map(obj, objCond);

		// Agrega FK
		TipoDocumentoEntity documento = new TipoDocumentoEntity();
		documento.setCodigo(obj.getTipodocumento().getCodigo());
		objCond.setTipodocumento(documento);

		return modelMapper.map(repositorio.save(objCond), ConductorDTO.class);
	}

	@Override
	public ConductorDTO delete(Long id) {
		ConductorEntity objCond = repositorio.findById(id).get();
		objCond.setEstado(false);
		return modelMapper.map(repositorio.save(objCond), ConductorDTO.class);
	}

	@Override
	public ConductorDTO enable(Long id) {
		ConductorEntity objCond = repositorio.findById(id).get();
		objCond.setEstado(true);
		return modelMapper.map(repositorio.save(objCond), ConductorDTO.class);
	}

	@Override
	public Page<ConductorDTO> findPage(int pagina, int cantidad) {
		Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
		Page<ConductorEntity> page = repositorio.findAll(pageable);
		return page.map(m -> modelMapper.map(m, ConductorDTO.class));
	}

	@Override
	public Page<ConductorDTO> findCustomPage(int pagina, int cantidad) {
		Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
		Page<ConductorEntity> page = repositorio.findAllCustom(pageable);
		return page.map(m -> modelMapper.map(m, ConductorDTO.class));
	}

}
